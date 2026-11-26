async function verifyAccount(){
    const verificationCode=document.getElementById("verification_code").value;
    const code={
        verificationCode:verificationCode
    };
    const codeJSON=JSON.stringify(code);
      const response = await fetch(
                "VerifyAccount",
        {
                method:"POST",
                body :codeJSON,
                header:{
                "Content-Type" : "application/json"
                }
        });
        
        if(response.ok){
            const responseJSON= await response.json();
            if(responseJSON.status){
                window.location="index.html";
            }else{
                if(responseJSON.message==="1"){ //Email not found
                    window.location="login-register.html";
                }else{
                    document.getElementById("message").innerHTML=responseJSON.message;
                }
                
            }
        }else{
            document.getElementById("message").innerHTML="Verification Failed.Please try again";
        }
}


