package com.ananya.ecommerceapp.service;
import com.ananya.ecommerceapp.entity.User;
import com.ananya.ecommerceapp.repository.UserRepository;
import com.ananya.ecommerceapp.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class UserServiceTest {
  @Mock
  private UserRepository userRepository;
  @Mock
  private PasswordEncoder passwordEncoder;
  @InjectMocks
  private UserService userService;
  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }
  @Test
  void testRegisterSuccess() {
    User u = new User();
    u.setName("Alice");
    u.setEmail("alice@example.com");
    u.setPassword("plaintext");
    u.setRole("CUSTOMER");
    when(userRepository.findByEmail("alice@example.com")).thenReturn(Optional.empty());
    when(passwordEncoder.encode("plaintext")).thenReturn("encoded");
    when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
      User arg = invocation.getArgument(0);
      arg.setId(5L);
      return arg;
    });
    User saved = userService.register(u);
    assertNotNull(saved);
    assertEquals(5L, saved.getId());
    assertEquals("encoded", saved.getPassword());
    verify(userRepository, times(1)).save(any(User.class));
  }
  @Test
  void testRegisterDuplicateEmail() {
    User existing = new User();
    existing.setId(1L);
    existing.setEmail("bob@example.com");
    when(userRepository.findByEmail("bob@example.com")).thenReturn(Optional.of(existing));
    User u = new User();
    u.setEmail("bob@example.com");
    u.setPassword("pw");
    RuntimeException ex = assertThrows(RuntimeException.class, () -> userService.register(u));
    assertEquals("Email already exists", ex.getMessage());
    verify(userRepository, never()).save(any());
  }
}
