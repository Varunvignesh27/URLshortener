It's a URL shortener.Under Construction → Progress given below

In Backend :
    ~ Functions are added shorten with randomShortener,redirect ,expiration along 
      with scheduled cleanup ,Error Handling ,caching(spring cache ,caffeine), validation,Rate limiting.

    ~ Need to do CAPTCHA to verification of request.

In Frontend :
     ~ pages and component created 

     ~Need to add Unshorten page,Click count page.

In Integration :
     ~ intgration are done without reverse proxy
     ~ redirect frontend to backend and redirect

for Production :
     ~ Railway for frontend and backend
     ~ TiDB cloud for MySQL DB (upto 5 GiB free storage)


     Url     : https://shortlyurll.up.railway.app/
     Api url : https://api-shortlyurl.up.railway.app

for Deploy : 
     ~ Domain searching...