<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${recipe.title}</title>
</head>
<body>
<h1>${recipe.title}</h1>

<#if recipe.imageUrl?has_content>
    <img src="${recipe.imageUrl}" alt="${recipe.title}" width="300" />
</#if>

<h3>Ингредиенты:</h3>
<#if ingredientNames?size == 0>
    <p>Ингредиенты не найдены</p>
<#else>
    <ul>
        <#list ingredientNames as ing>
            <li>${ing}</li>
        </#list>
    </ul>
</#if>

<h3>Теги:</h3>
<#if tagNames?size == 0>
    <p>Теги не найдены</p>
<#else>
    <ul>
        <#list tagNames as tag>
            <li>${tag}</li>
        </#list>
    </ul>
</#if>

<h3>Инструкции:</h3>
<#if recipe.instructions?has_content>
    <div>${recipe.instructions?no_esc}</div>
<#else>
    <p>Инструкции не найдены</p>
</#if>

<#if isFav>
    <form action="/recipes/${recipe.apiId}/unfavorite" method="post" style="display:inline;">
        <button type="submit">Убрать из избранного</button>
    </form>
<#else>
    <form action="/recipes/${recipe.apiId}/favorite" method="post" style="display:inline;">
        <button type="submit">Добавить в избранное</button>
    </form>
</#if>

<p><a href="/account">Назад в кабинет</a> | <a href="/recipes/search">Новый поиск</a></p>
</body>
</html>
