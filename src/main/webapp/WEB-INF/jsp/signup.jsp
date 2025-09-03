<html>
<head>
    <title>Signup</title>
    <style>.error { color: red; }</style>
    <script>
        function validateForm() {
            let email = document.forms["signupForm"]["email"].value;
            let phone = document.forms["signupForm"]["phone"].value;
            let password = document.forms["signupForm"]["password"].value;
            let emailRegex = /^[\\w.-]+@[\\w.-]+\\.\\w{2,}$/;
            let phoneRegex = /^\\d{10}$/;
            let passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$/;

            let valid = true;
            document.getElementById("emailError").innerHTML = "";
           Error").innerHTML = "";
            document.getElementById("passwordError").innerHTML = "";

            if (!emailRegex.test(email)) {
                document.getElementById("emailError").innerHTML = "Invalid email format";
                valid = false;
            }
            if (!phoneRegex.test(phone)) {
                document.getElementById("phoneError").innerHTML = "Phone number must be 10 digits";
                valid = false;
            }
            if (!passwordRegex.test(password)) {
                document.getElementById("passwordError").innerHTML = "Password must be 8+ chars with uppercase, lowercase, digit, and special char";
                valid = false;
            }

            return valid;
        }
    </script>
</head>
<body>
    <h2>Signup</h2>
    <form name="signupForm" action="/SignupServlet" method="post" onsubmit="return validateForm();">
        Name: <input type="text" name="name" required><br>
        Email: <input type="text" name="email" required><span id="emailError" class="error"></span><br>
        Password: <input type="password" name="password" required><span id="passwordError" class="error"></span><br>
        Phone: <input type="text" name="phone" required><span id="phoneError" class="error"></span><br>
        <input type="submit" value="Signup">
    </form>
</body>
</html>