package com.example.demo.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.UserService;

@Service
public class ServiceImpl implements UserService {

    private final UserRepository Repository;

    public ServiceImpl(UserRepository Repository) {
        this.Repository = Repository;
    }

    // Save
    @Override
    public User saveUser(User user) {

        return Repository.save(user);
    }

    // Get All
    @Override
    public List<User> getAllUsers() {

        return Repository.findAll();
    }

    // Get By Id
    @Override
    public User getUserById(Long id) {

        return Repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with id: " + id)
                );
    }

    // Update
    @Override
    public User updateUser(Long id, User user) {

        User existingUser = Repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with id: " + id)
                );

        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setMaidenName(user.getMaidenName());
        existingUser.setAge(user.getAge());
        existingUser.setGender(user.getGender());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());
        existingUser.setBirthDate(user.getBirthDate());
        existingUser.setImage(user.getImage());
        existingUser.setBloodGroup(user.getBloodGroup());
        existingUser.setHeight(user.getHeight());
        existingUser.setWeight(user.getWeight());
        existingUser.setEyeColor(user.getEyeColor());

        existingUser.setHair(user.getHair());

        existingUser.setIp(user.getIp());

        existingUser.setAddress(user.getAddress());

        existingUser.setMacAddress(user.getMacAddress());
        existingUser.setUniversity(user.getUniversity());

        existingUser.setBank(user.getBank());

        existingUser.setCompany(user.getCompany());

        existingUser.setEin(user.getEin());
        existingUser.setSsn(user.getSsn());
        existingUser.setUserAgent(user.getUserAgent());

        existingUser.setCrypto(user.getCrypto());

        existingUser.setRole(user.getRole());

        return Repository.save(existingUser);
    }

    // Delete
    @Override
    public void deleteUser(Long id) {

        User existingUser = Repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with id: " + id)
                );

        Repository.delete(existingUser);
    }
}