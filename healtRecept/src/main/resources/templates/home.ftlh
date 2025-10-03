<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Главная</title>
</head>
<body>
<h1>Добро пожаловать, ${username}!</h1>
<p>
    <a href="/recipes/search">Поиск рецептов</a> |
    <a href="/account">Личный кабинет</a> |
<form action="/signOut" method="post" style="display:inline">
    <button type="submit">Выйти</button>
</form>
</p>
</body>
</html>
