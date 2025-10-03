<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Sign Up</title></head>
<body>
<h1>Register</h1>
<form action="/signUp" method="post">
    <label>Username: <input type="text" name="username" value="${userForm.username!}"/></label><br/>
    <label>Email:    <input type="email" name="email"    value="${userForm.email!}"/></label><br/>
    <label>Password: <input type="password" name="password"/></label><br/>
    <button type="submit">Sign Up</button>
</form>
<p>Уже есть аккаунт? <a href="/signIn">Sign In</a></p>
</body>
</html>
