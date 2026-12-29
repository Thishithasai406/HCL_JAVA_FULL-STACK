# FakeStore Product API

A Spring Boot REST API that provides local Product CRUD operations backed by Spring Data JPA and H2, plus read-only integration with the public FakeStore API.

## Requirements
- JDK 17+
- Maven 3.6+

## Run the application

```bash
mvn clean spring-boot:run
```

Base URL: `http://localhost:8080`

H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa`
- Password: leave blank

## Local Product API

All locally created products are stored in the H2 database.

### Create product
`POST /api/products`

```json
{
  "title": "Laptop",
  "price": 55000.00,
  "description": "A sample laptop",
  "category": "electronics",
  "image": "https://example.com/laptop.jpg"
}
```

Expected: `201 Created`

### Get all products
`GET /api/products`

Optional pagination and sorting:
`GET /api/products?page=0&size=5&sortBy=price&direction=desc`

Expected: `200 OK`. The response is a Spring Data `Page` object containing `content`, `totalElements`, `totalPages`, `number`, and related metadata.

### Get product by ID
`GET /api/products/1`

Expected: `200 OK`; unknown IDs return `404 Not Found`.

### Update product
`PUT /api/products/1`

Send the same JSON shape as Create. This is a full update, so all required fields must be supplied.

Expected: `200 OK`

### Delete product
`DELETE /api/products/1`

Expected: `204 No Content`; unknown IDs return `404 Not Found`.

## FakeStore API integration

These endpoints retrieve data from `https://fakestoreapi.com` and do not save it in the local H2 database.

- `GET /api/products/fakestore` — fetch all FakeStore products.
- `GET /api/products/fakestore/1` — fetch one FakeStore product.

The FakeStore endpoints require an internet connection.

## Validation and error handling

- `title`: required, not blank, maximum 120 characters.
- `price`: required, greater than zero, maximum 8 integer digits and 2 decimal digits.
- `description`, `category`, and `image`: maximum lengths are enforced.
- Invalid request bodies return `400 Bad Request` with field-level messages.
- Missing local products return `404 Not Found`.
- Unexpected server errors return `500 Internal Server Error`.

## Postman testing checklist

Set `Content-Type: application/json` for POST and PUT requests.

1. POST `http://localhost:8080/api/products` with the sample JSON above.
2. GET `http://localhost:8080/api/products`.
3. GET `http://localhost:8080/api/products/1` (use the ID returned by POST).
4. PUT `http://localhost:8080/api/products/1` with changed values.
5. GET `http://localhost:8080/api/products?page=0&size=5`.
6. DELETE `http://localhost:8080/api/products/1`.
7. GET the deleted ID and confirm `404 Not Found`.
8. POST with `"title": ""` or `"price": 0` and confirm `400 Bad Request`.
9. GET `/api/products/fakestore` and `/api/products/fakestore/1`.

## GitHub submission

```bash
git init
git add .
git commit -m "Build Spring Boot FakeStore Product API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/fakestore-product-api.git
git push -u origin main
```

Create an empty public repository on GitHub named `fakestore-product-api` first, then replace `YOUR_USERNAME` with your GitHub username.
