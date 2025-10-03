
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Найти рецепт</title>
</head>
<body>
<h1>Найти рецепт</h1>

<form action="/recipes/do-search" method="get">
    <input type="text" name="query" value="${query}" placeholder="Введите ингредиент или название"/>
    <button type="submit">Найти</button>
</form>

<hr/>

<#if results?has_content>
    <h2>Результаты поиска по запросу «${query}»: </h2>
    <ul>
        <#list results as recipe>
            <li>
                <a href="/recipes/${recipe.id}">
                    ${recipe.title}
                </a>
                <#if recipe.imageUrl?has_content>
                    <br/>
                    <img src="${recipe.imageUrl}" alt="${recipe.title}" width="200"/>
                </#if>
            </li>
        </#list>
    </ul>
<#else>
    <p>По запросу «${query}» ничего не найдено.</p>
</#if>

<hr/>
<p><a href="/home">← На главную</a></p>
<p><a href="/account">← В личный кабинет</a></p>
</body>
</html>
