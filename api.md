

### Обновление пользователя
`PATCH /users/{userId}`

**request**
```json
{
  "name": "ИМЯ",
  "login": "ЛОГИН",
  "email": "ПОЧТА@mail.com"
}
```

**response**
```json
{
  "id": 1,
  "name": "ИМЯ",
  "login": "ЛОГИН",
  "email": "ПОЧТА@mail.com",
  "createdAt": "2025-12-12T12:12"
}
```

### Обновление поста
`PATCH /posts/{postId}`

**request**

```json
{
  "description": "НОВОЕ ОПИСАНИЕ ПОСТА"
}
```

**response**
```json
{
  "id": 1,
  "description": "НОВОЕ ОПИСАНИЕ ПОСТА",
  "createdAt": "2025-10-04T20:20:20",
  "author": "bob"
}
```



### Создание комментария

`POST /posts/{postId}/comments`

**запроc**
```json
{
  "text": "ТЕКСТ КОММЕНТАРИЯ",
  "authorId": 1
}
```

**ответ**
```json
{
  "id": 1,
  "text": "ТЕКСТ КОММЕНТАРИЯ",
  "author": {
    "id": 1,
    "name": "Bob"
  },
  "createdAt": "2025-12-12T12:12"
}
```


```json

```