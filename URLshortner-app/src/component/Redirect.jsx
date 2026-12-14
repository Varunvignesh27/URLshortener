import { isAxiosError } from 'axios'
import { useEffect } from 'react'
import { useNavigate, useParams } from 'react-router';
import axios from '../api/axios'

function Redirect() {
    
    const {shortUrl} = useParams();
    const navigate = useNavigate();

    useEffect(()=>{
        const backendUrl = import.meta.env.VITE_API_URL;
        const controller = new AbortController()
        let isActive = true

        const checkAndRedirect = () => {
            axios.get(`/check/${shortUrl}`, { signal: controller.signal })
                .then(() => {
                    if (isActive) {
                        window.location.replace(`${backendUrl}/api/${shortUrl}`);
                    }
                })
                .catch((error) => {
                    if (!isActive || controller.signal.aborted) return

                    const statusCode = isAxiosError(error)
                        ? error.response?.status || 500
                        : 500
                    const message = isAxiosError(error)
                        ? error.response?.data?.message || 'URL not found or expired.'
                        : 'Unable to open this shortened URL.'

                    navigate('/error', {
                        replace: true,
                        state: { statusCode, message },
                    })
                })
        }

        const handlePrerenderActivation = () => {
            document.removeEventListener('prerenderingchange', handlePrerenderActivation)
            checkAndRedirect()
        }

        if (document.prerendering) {
            document.addEventListener('prerenderingchange', handlePrerenderActivation)
        } else {
            checkAndRedirect()
        }

        return () => {
            isActive = false
            controller.abort()
            document.removeEventListener('prerenderingchange', handlePrerenderActivation)
        }
    }, [shortUrl, navigate])

return null;
}

export default Redirect