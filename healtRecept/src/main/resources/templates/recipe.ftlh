
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>${recipe.title}</title>
</head>
<body>
<h1>${recipe.title}</h1>

<#if recipe.imageUrl?has_content>
    <img src="${recipe.imageUrl}" alt="${recipe.title}" style="max-width: 400px;" />
</#if>

<h3>Описание:</h3>
<#if recipe.description?has_content>
    <div>${recipe.description?no_esc}</div>
<#else>
    <p>Описание отсутствует.</p>
</#if>

<h3>Инструкции:</h3>
<#if recipe.instructions?has_content>
    <div>${recipe.instructions?no_esc}</div>
<#else>
    <p>Инструкций нет.</p>
</#if>

<p><a href="/account">← Вернуться в личный кабинет</a></p>
<p><a href="/">← На главную</a></p>
</body>
</html>
