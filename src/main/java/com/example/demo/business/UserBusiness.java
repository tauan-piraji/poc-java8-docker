package com.example.demo.business;

import com.example.demo.domain.dto.UserDTO;
import com.example.demo.domain.dto.UserResponseDTO;
import com.example.demo.domain.entity.User;
import com.example.demo.domain.enums.UserRoleEnum;
import com.example.demo.exception.IntegrationException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserBusiness implements UserService {

    public static final UserRoleEnum USUARIO_NORMAL = UserRoleEnum.USER;

    private final UserMapper userMapper;
    private final UserRepository userRepository;
//    private PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO getUserById(Long userId) {

        log.info("Iniciando busca dos Usuário por ID.");

        if(userId == null) {
            throw new IntegrationException("Erro ao buscar usúario: campo id não pode ser null" , HttpStatus.INTERNAL_SERVER_ERROR.value(), "");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IntegrationException("Usuário não encontrado com ID: " + userId, HttpStatus.NOT_FOUND.value(), "blabla"));


        log.info("Usuário encontrado com sucesso.");
        return userMapper.convertToUserResponseDTO(user);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToUserResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        try {
            User user = User.builder()
                    .name(userDTO.getName())
                    .age(userDTO.getAge())
                    .email(userDTO.getEmail())
                    .password(userDTO.getPassword())//(passwordEncoder.encode(userDTO.getPassword()));
                    .roles(USUARIO_NORMAL)
                    .build();

            User savedUser = userRepository.save(user);
            userDTO.setId(savedUser.getId());
            return userDTO;

        } catch (DataIntegrityViolationException ex) {
            throw new IntegrationException("Erro ao criar usuário: " + userDTO.getName(), HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
        } catch (Exception ex) {
            throw new IntegrationException("Erro ao criar usuário: " + userDTO.getName(), HttpStatus.INTERNAL_SERVER_ERROR.value(),ex.getMessage());
        }
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    //Utilitarios sempre no fim da pag
    private UserResponseDTO convertToUserResponseDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .email(user.getEmail())
                .build();
    }
}
