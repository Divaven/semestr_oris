<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Sign In</title></head>
<body>
<h1>Login</h1>
<form action="/signIn" method="post">
    <label>Email:    <input type="email"    name="email"/></label><br/>
    <label>Password: <input type="password" name="password"/></label><br/>
    <button type="submit">Sign In</button>
</form>
<p>Нет аккаунта? <a href="/signUp">Sign Up</a></p>
</body>
</html>
