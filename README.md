# User CRUD Application

## Overview
This project is a simple User CRUD (Create, Read, Update, Delete) application that allows for user registration and login functionalities. It is structured in a way that separates concerns into models, use cases, and repositories.

## Project Structure
```
user-crud-app
├── src
│   ├── users
│   │   ├── models
│   │   │   └── User.java
│   │   ├── useCases
│   │   │   └── UserUseCase.java
│   │   └── repository
│   │       └── UserRepository.java
│   └── Main.java
```

## Files Description

- **User.java**: Defines the `User` class with properties such as `name`, `email`, and `password`. It includes methods to get and set these properties.

- **UserUseCase.java**: Implements the CRUD operations for user registration and login. Key methods include:
  - `register(User user)`: Registers a new user.
  - `login(String email, String password)`: Authenticates a user.
  - `findByEmail(String email)`: Retrieves a user by their email.
  - `update(String email, User user)`: Updates user information.
  - `delete(String email)`: Deletes a user by their email.

- **UserRepository.java**: Handles data storage and retrieval for users. It provides methods for creating, reading, updating, and deleting user records.

- **Main.java**: The entry point of the application. Initializes the application and may include a command-line interface or web server setup for user interaction.

## Setup Instructions
1. Clone the repository to your local machine.
2. Navigate to the project directory.
3. Compile the Java files using your preferred Java compiler.
4. Run the `Main.java` file to start the application.

## Usage Examples
- To register a new user, call the `register` method with a `User` object.
- To log in, use the `login` method with the user's email and password.
- You can update user information by calling the `update` method with the user's email and the updated `User` object.
- To delete a user, use the `delete` method with the user's email.

## Contributing
Feel free to fork the repository and submit pull requests for any improvements or features you would like to add.