<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Редактирование профиля</title>
</head>
<body>
<h1>Профиль пользователя</h1>

<form action="/profile" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${profileForm.id}"/>

    <p>
        <label>Отображаемое имя:<br/>
            <input type="text" name="profileName" value="${profileForm.profileName!}"/>
        </label>
    </p>
    <p>
        <label>О себе (bio):<br/>
            <textarea name="bio" rows="5" cols="40">${profileForm.bio!}</textarea>
        </label>
    </p>

    <#if existingImageUrl?has_content>
        <p>Текущая аватарка:</p>
        <img src="${existingImageUrl}" alt="avatar" width="150"/>
    <#else>
        <p>Пока нет аватарки.</p>
    </#if>

    <p>
        <label>Загрузить новую аватарку:<br/>
            <input type="file" name="avatarFile" accept="image/*"/>
        </label>
    </p>

    <button type="submit">Сохранить</button>
</form>

<p><a href="/account">← Назад в личный кабинет</a></p>
</body>
</html>
