package users.useCases;

import java.util.ArrayList;
import java.util.List;
import users.models.User;

// Contenedor de metodos y atributos
public class UserUseCase { // Clase de las acciones a realizar el Use Case

    // Propiedad
    private final List<User> users; // Definicion Lista en memoria

    // Constructor
    public UserUseCase() {
        this.users = new ArrayList<>(); // Inicializacion - Preparar el uso de la lista.
    }

    // Register
    public String register(User user) {
        try {
            this.users.add(user); // Uso de la lista
            return "Usuario Registrado: " + user.getName() + " Email: " + user.getEmail();
        } catch (Exception e) {
            return "Ha ocurrido un error, intentelo nuevo";
        }
    }

    // Login
    public String login(String email, String password) {
        try {
            for (User user : users) {
                if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                    return "Login exitoso para: " + user.getName();
                }
            }
            return "Credenciales incorrectas.";
        } catch (Exception e) {
            return "Ha ocurrido un error, por favor intentelo nuevo";
        }
    }

    // Find by email
    public String findByEmail(String email) {
        try {
            for (User user : users) {
                if (user.getEmail().equals(email)) {
                    return "Usuario Encontrado: " + user.getName() + " Email: " + user.getEmail();
                }
            }
            return "Usuario no encontrado.";
        } catch (Exception e) {
            return "Ha ocurrido un error, por favor intentelo nuevo";
        }
    }

    // Update
    public String update(String email, User userIn) {
        try {
            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                if (user.getEmail().equals(email)) {
                    user.setName(userIn.getName());
                    user.setEmail(userIn.getEmail());
                    user.setPassword(userIn.getPassword());
                    return "Usuario Actualizado: " + user.getName() + " Email: " + user.getEmail();
                }
            }
            return "Usuario no encontrado.";
        } catch (Exception e) {
            return "Ha ocurrido un error, por favor intentelo nuevo";
        }
    }

    // Delete
    public String delete(String email) {
        try {
            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                if (user.getEmail().equals(email)) {
                    users.remove(i);
                    return "Usuario Eliminado correctamente.";
                }
            }
            return "Usuario no encontrado.";
        } catch (Exception e) {
            return "Ha ocurrido un error, por favor intentelo nuevo";
        }
    }
}