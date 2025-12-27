    package com.examly.springapp.controller;

    import java.util.ArrayList;
    import java.util.List;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.PageImpl;
    import org.springframework.data.domain.PageRequest;

    import com.examly.springapp.model.User;

    @RestController  
    @RequestMapping("/api/users")  
    public class UserController {  

        private List<User> users = new ArrayList<>();  
        private  int idCounter = 1;  

        @PostMapping  
        @ResponseStatus(HttpStatus.CREATED)
        public User addUser(@RequestBody User user) {  
            user.setId(idCounter++);  
            users.add(user);  
            return user;  
        }  

        @GetMapping  
        public List<User> getAllUsers() {  
            return users;  
        }  

        @GetMapping("/{id}")  
        public User getUserById(@PathVariable int id) {  
            for (User user : users) {  
                if (user.getId() == id) {  
                    return user;  
                }  
            }  
            return null;  
        }  

        @PutMapping("/{id}") 
        public User updateUser(@PathVariable int id, @RequestBody User updatedUser) {  
            for (User user : users) {  
                if (user.getId() == id) {  
                    user.setUsername(updatedUser.getUsername());  
                    user.setFullName(updatedUser.getFullName());  
                    user.setEmail(updatedUser.getEmail());

    
    ;return user;  
                }  
            }  
            return null;  
        }

        @GetMapping("/page/{pageNumber}/{pageSize}")
        public Page<User> getUsersWithPagination(@PathVariable int pageNumber, @PathVariable int pageSize) {
            PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
            int start = (int) pageRequest.getOffset();
            int end = Math.min((start + pageRequest.getPageSize()), users.size());
            List<User> pageContent = start < users.size() ? users.subList(start, end) : new ArrayList<>();
            return new PageImpl<>(pageContent, pageRequest, users.size());
        }

        @GetMapping("/role/{role}")
        public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
            List<User> filteredUsers = new ArrayList<>();
            for (User user : users) {
                if (user.getRole() != null && user.getRole().equals(role)) {
                    filteredUsers.add(user);
                }
            }
            if (filteredUsers.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found with role: " + role);
            }
            return ResponseEntity.ok(filteredUsers);
        }

        @GetMapping("/email/{email}")
        public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
            for (User user : users) {
                if (user.getEmail() != null && user.getEmail().equals(email)) {
                    return ResponseEntity.ok(user);
                }
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with email: " + email);
        }
    }