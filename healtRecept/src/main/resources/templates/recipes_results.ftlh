<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Результаты поиска</title>
</head>
<body>
<h1>Результаты по «${query}»</h1>

<#if results?size == 0>
    <p style="color:red;">Ничего не найдено.</p>
<#else>
    <#list results as recipe>
        <div style="border:1px solid #ddd; padding:10px; margin-bottom:15px;">
            <h2>${recipe.title}</h2>

            <#if recipe.imageUrl?has_content>
                <img src="${recipe.imageUrl}" alt="${recipe.title}" width="200" />
            </#if>

            <h3>Ингредиенты:</h3>
            <#if recipe.ingredientNames?size == 0>
                <p>Ингредиенты не найдены</p>
            <#else>
                <ul>
                    <#list recipe.ingredientNames as ing>
                        <li>${ing}</li>
                    </#list>
                </ul>
            </#if>

            <h3>Теги:</h3>
            <#if recipe.tagNames?size == 0>
                <p>Теги не найдены</p>
            <#else>
                <ul>
                    <#list recipe.tagNames as tag>
                        <li>${tag}</li>
                    </#list>
                </ul>
            </#if>

            <h3>Инструкции:</h3>
            <#if recipe.instructionsHtml?has_content>
                <div>${recipe.instructionsHtml?no_esc}</div>
            <#else>
                <p>Инструкции не найдены</p>
            </#if>

            <#assign keyApiId = recipe.apiId?string("0")>
            <#assign isFav = favoritesMap[keyApiId]!false />

            <#if isFav>
                <form action="/recipes/${keyApiId}/unfavorite" method="post" style="display:inline;">
                    <!-- Передаём query, чтобы вернуться на ту же страницу поиска -->
                    <input type="hidden" name="query" value="${query}" />
                    <button type="submit">Убрать из избранного</button>
                </form>
            <#else>
                <form action="/recipes/${keyApiId}/favorite" method="post" style="display:inline;">
                    <input type="hidden" name="query" value="${query}" />
                    <button type="submit">Добавить в избранное</button>
                </form>
            </#if>

        </div>
    </#list>
</#if>

<p>
    <a href="/recipes/search">Новый поиск</a> |
    <a href="/home">Главная</a>
</p>
</body>
</html>
