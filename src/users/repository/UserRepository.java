package users.repository;

import java.util.ArrayList;
import java.util.List;
import users.models.User;

public class UserRepository { // Clase para manipular usuarios 

    private final List<User> users; // Almacenar usuarios en memoria

    public UserRepository() { // Constructor
        this.users = new ArrayList<>(); // Iniciarlizar lista 
    }

    // Create
    public void create(User user) {
        users.add(user); // agregar usuario 
    }

    // Read
    public List<User> read() {
        return new ArrayList<>(users); // Devolver copia 
    }

    // Update
    public boolean update(String email, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getEmail().equals(email)) {
                users.set(i, updatedUser); //Actualiza
                return true; 
            }
        }
        return false; // Si no hay usuario encontrado incialmente 
    }

    // Delete
    public boolean delete(String email) {
        return users.removeIf(user -> user.getEmail().equals(email)); // Borrar usuario por email
    }

    // Find by email
    public User findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return user; // Devuelve el user que corresponde a ese correo 
            }
        }
        return null; 
    }
}