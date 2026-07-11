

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




```json
{
    "message": "Validation failed for argument [0] in public com.example.springjpaalibek.dto.UserDto com.example.springjpaalibek.controller.UserController.create(com.example.springjpaalibek.dto.UserCreateDto) with 2 errors: [Field error in object 'userCreateDto' on field 'email': rejected value [null]; codes [NotBlank.userCreateDto.email,NotBlank.email,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [userCreateDto.email,email]; arguments []; default message [email]]; default message [Почта не должна быть пустой]] [Field error in object 'userCreateDto' on field 'login': rejected value [null]; codes [NotBlank.userCreateDto.login,NotBlank.login,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [userCreateDto.login,login]; arguments []; default message [login]]; default message [Логин не должен быть пустым]]",
    "timestamp": "2026-02-15T19:20:46.987925"
}
```

```json
{
    "message": "Почта не должна быть пустой, Логин не должен быть пустым",
    "timestamp": "2026-02-15T19:20:46.987925"
}
```

```json
{
    "fields": [
      "Почта не должна быть пустой",
      "Логин не должен быть пустым"
    ],
    "timestamp": "2026-02-15T19:20:46.987925"
}
```