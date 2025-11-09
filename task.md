# Задача

Дополнить эндпойнт `GET /users/{userId}`, так чтобы тело ответа получился таким:
```json
{
  "id": 1,
  "name": "ИМЯ",
  "login": "ЛОГИН",
  "email": "почта",
  "createdAt": "2025-12-12T12:12:12",
  "posts": [
    {
      "id": 1,
      "description": "ОПИСАНИЕ ПОСТА",
      "createdAt": "2025-12-12T12:12:12"
    },
    {
      "id": 2,
      "description": "ОПИСАНИЕ ПОСТА",
      "createdAt": "2025-12-12T12:12:12"
    },
    {
      "id": 3,
      "description": "ОПИСАНИЕ ПОСТА",
      "createdAt": "2025-12-12T12:12:12"
    }
  ]
}
```



### Создание поста

`POST /posts?authorId={authorId}`

**request**

```json
{
  "description": "ОПИСАНИЕ ПОСТА"
}
```

**response**
```json
{
  "id": 1,
  "description": "ОПИСАНИЕ ПОСТА",
  "createdAt": "2025-10-04T20:20:20",
  "author": "bob"
}
```



### Задача: лайк комментария
`PUT /posts/{postId}/comments/{commentId}?userId={userId}` - создание лайка

`DELETE /posts/{postId}/comments/{commentId}?userId={userId}` - удаление лайка

`GET /posts/{id}`
```json
{
  "id": 1,
  "description": "ОПИСАНИЕ",
  "createdAt": "2000-10-10T10:10",
  "author": "АВТОР",
  "comments": [
    {
      "id": 1,
      "text": "ТЕКСТ КОММЕНТАРИЯ",
      "createdAt": "2000-10-10T10:10",
      "author": "АВТОР",
      "likes": 4
    }
  ],
  "likes": 1
}
```



