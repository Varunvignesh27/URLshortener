import axios from 'axios';
import React, { useEffect } from 'react'
import { useNavigate, useParams } from 'react-router';

function Redirect() {
    
    const {shortUrl} = useParams();
    const navigate = useNavigate();

    useEffect(()=>{
        const backendUrl = import.meta.env.VITE_API_URL;

        axios.get(`/check/${shortUrl}`)
        .then(()=>{
            window.location.replace(`${backendUrl}/${shortUrl}`);
        }).catch((error)=>{
            const status = error.response?.status || 500;
            const message = error.response?.data?.message || 'URL not found or expired.';

            navigate('/error',{
                replace:true,
                state : {status,message}
            })

        })
    })

return null;
}

export default Redirect