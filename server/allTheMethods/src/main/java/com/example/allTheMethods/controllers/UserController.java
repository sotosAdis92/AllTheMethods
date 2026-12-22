package com.example.allTheMethods.controllers;

import com.example.allTheMethods.dto.request.UpdateUserRequest;
import com.example.allTheMethods.dto.response.UserResponse;
import com.example.allTheMethods.exception.FileDeleteFailedException;
import com.example.allTheMethods.exception.FileFailedUploadException;
import com.example.allTheMethods.service.UsersService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    private final UsersService usersService;

    public UserController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping("/username")
    public UserResponse getUserName(){
        return usersService.getUserName();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponse>> getAllUsers(
            @RequestParam(value = "pageNo", required = false, defaultValue = "1") int pageNo,
            @RequestParam(value = "pageSize", required = false, defaultValue = "30") int pageSize,
            @RequestParam(value = "sortBy", required = false, defaultValue = "id") String sortBy,
            @RequestParam(value = "sortDir", required = false, defaultValue = "DESC") String sortDir
    ){
        Sort sort = null;
        sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Page<UserResponse> users = usersService.getAllUsers(PageRequest.of(pageNo-1,pageSize, sort));
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        usersService.deleteUser(id);
        return ResponseEntity.ok("Deleted user");
    }

    @PutMapping("/details/{id}")
    public ResponseEntity<String> updateUserAccount(@PathVariable int id,@RequestBody UpdateUserRequest updateUserRequest){
        usersService.updateUserAccount(id, updateUserRequest);
        return ResponseEntity.ok("User updated");
    }

    @PostMapping("/{id}/image")
    public ResponseEntity<UserResponse> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file){
        try{
            return ResponseEntity.ok(usersService.uploadImage(id,file));
        } catch (IOException exception){
            throw new FileFailedUploadException(exception);
        }
    }

    @DeleteMapping("/{id}/image")
    public ResponseEntity<UserResponse> deleteImage(@PathVariable Long id){
        try{
            return ResponseEntity.ok(usersService.deleteImage(id));
        } catch (IOException exception) {
            throw new FileDeleteFailedException(exception);
        }
    }

}
