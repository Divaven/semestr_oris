<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Поиск рецептов</title>
</head>
<body>
<h1>Найти рецепт</h1>

<form action="/recipes/search" method="get">
    <input type="text" name="q" placeholder="Введите ключевое слово" value="${q!}"/>
    <button type="submit">Найти</button>
</form>

<#if results?? && results?size gt 0>
    <h2>Результаты поиска для «${q}»:</h2>
    <ul>
        <#list results as recipe>
            <li>
                <a href="/recipe/${recipe.recipeId}">${recipe.title}</a>
            </li>
        </#list>
    </ul>
<#elseif q??>
    <p>По запросу «${q}» ничего не найдено.</p>
</#if>

<p><a href="/">← На главную</a></p>
<p><a href="/account">← В личный кабинет</a></p>
</body>
</html>
