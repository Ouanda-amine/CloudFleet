package cloudfleet.cloudfleet.Services;

import cloudfleet.cloudfleet.DTO.CreateDriverDTO;
import cloudfleet.cloudfleet.DTO.DriverDTO;
import cloudfleet.cloudfleet.Mapper.DriverMapper;
import cloudfleet.cloudfleet.Model.Driver;
import cloudfleet.cloudfleet.Model.DriverStatus;
import cloudfleet.cloudfleet.Repository.DriverRepository;
import cloudfleet.cloudfleet.Repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class DriverServiceTest {

     @Mock private DriverRepository driverRepository;
     @Mock private UserRepository userRepository;
     @Mock private DriverMapper driverMapper;
     @Mock private PasswordEncoder passwordEncoder;

     @InjectMocks private   DriverService driverService;

    @Test
    void createDriver() {

        CreateDriverDTO dto = new CreateDriverDTO(
                "Leo","Messi","leomessi@cloudfleet.com",
                "messi1230","06666610","LM10"
        );

        Driver driver = new Driver();

        DriverDTO att = new DriverDTO( 1L,"Leo","Messi","leomessi@cloudfleet.com",
                "06666610","LM10" , DriverStatus.AVAILABLE , true , List.of());

        when(userRepository.existsByEmail("leomessi@cloudfleet.com")).thenReturn(false);
        when(driverMapper.ToEntity(dto)).thenReturn(driver);
        when(passwordEncoder.encode("messi1230")).thenReturn("hashedPassword");
        when(driverRepository.save(driver)).thenReturn(driver);
        when(driverMapper.ToDTO(driver)).thenReturn(att);

        DriverDTO result = driverService.CreateDriver(dto);

        assertEquals(att, result);
        assertEquals("hashedPassword", driver.getPassword());
        assertTrue(driver.isEnabled());
        assertEquals(DriverStatus.AVAILABLE, driver.getStatus());
        verify(driverRepository).save(driver);
    }
}