
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Личный кабинет</title>
</head>
<body>
<h1>Добро пожаловать, ${user.username}! (Email: ${user.email})</h1>

<h2>Избранные рецепты:</h2>
<#if user.favoriteRecipes?? && (user.favoriteRecipes?size > 0)>
    <ul>
        <#list user.favoriteRecipes as recipe>
            <li>
                <a href="/recipe/${recipe.recipeId}">${recipe.title}</a>
            </li>
        </#list>
    </ul>
<#else>
    <p>У вас пока нет избранных рецептов.</p>
</#if>

<br/>
<a href="/profile">
    <button type="button">Редактировать профиль</button>
</a>

<br/><br/>
<a href="/logout">Выйти</a>
</body>
</html>
