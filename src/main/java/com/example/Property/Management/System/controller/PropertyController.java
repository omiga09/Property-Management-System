package com.example.Property.Management.System.controller;

import com.example.Property.Management.System.dto.RealPropertyDto;
import com.example.Property.Management.System.entity.RealProperty;
import com.example.Property.Management.System.mappers.PropertyMapper;
import com.example.Property.Management.System.repository.RealPropertyRepository;
import com.example.Property.Management.System.service.PropertyService;
import com.example.Property.Management.System.JwtUtil;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.AccessDeniedException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PropertyController {

    private final PropertyService propertyService;
    private final RealPropertyRepository realPropertyRepository;
    private final PropertyMapper propertyMapper;
    private final JwtUtil jwtUtil;

    @Autowired
    public PropertyController(PropertyService propertyService,
                              RealPropertyRepository realPropertyRepository,
                              PropertyMapper propertyMapper,
                              JwtUtil jwtUtil) {
        this.propertyService = propertyService;
        this.realPropertyRepository = realPropertyRepository;
        this.propertyMapper = propertyMapper;
        this.jwtUtil = jwtUtil;
    }

    @PatchMapping("/properties/{id}")
    public ResponseEntity<?> patchProperty(@PathVariable Integer id,
                                           @RequestBody Map<String, Object> updates,
                                           @RequestHeader("Authorization") String token) {
        try {
            String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));

            RealProperty updatedProperty = propertyService.applyPatch(id, updates, email);
            return ResponseEntity.ok().body(updatedProperty);

        } catch (AccessDeniedException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not have permission to edit this property.: " + ex.getMessage());
        } catch (EntityNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Property not found: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("Invalid patch data: " + ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + ex.getMessage());
        }
    }

    @GetMapping("/properties")
    public List<RealProperty> getMyProperties(@RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        return realPropertyRepository.findBySellerEmail(email);
    }

    @GetMapping("/properties/{id}")
    public ResponseEntity<?> getPropertyById(@PathVariable Integer id,
                                             @RequestHeader("Authorization") String token) {
        try {
            String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
            RealPropertyDto propertyDto = propertyService.getPropertyById(id, email);
            return ResponseEntity.ok(propertyDto);
        } catch (AccessDeniedException ex) {
            return ResponseEntity.status(403).body("Access denied: " + ex.getMessage());
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @PostMapping("/properties")
    public ResponseEntity<RealProperty> createProperty(@RequestBody RealPropertyDto dto,
                                                       @RequestHeader("Authorization") String token) {
        String jwtToken = token.replace("Bearer ", "");
        RealProperty savedProperty = propertyService.createProperty(dto, jwtToken);
        return ResponseEntity.ok(savedProperty);
    }

    @DeleteMapping("/properties/{id}")
    public ResponseEntity<?> deleteProperty(@PathVariable Integer id,
                                            @RequestHeader("Authorization") String token) {
        try {
            String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
            propertyService.deleteProperty(id, email);
            return ResponseEntity.ok().build();
        } catch (AccessDeniedException ex) {
            return ResponseEntity.status(403).body("Access denied: " + ex.getMessage());
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @PutMapping("/properties/{id}/mark-sold")
    public ResponseEntity<RealProperty> markAsSold(@PathVariable Integer id) {
        RealProperty updatedProperty = propertyService.markAsSold(id);
        return ResponseEntity.ok(updatedProperty);
    }

    @GetMapping("/properties/paged")
    public ResponseEntity<Page<RealPropertyDto>> getPropertiesPaged(
            Pageable pageable,
            @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        Page<RealProperty> propertyPage = realPropertyRepository.findBySellerEmail(email, pageable);
        Page<RealPropertyDto> dtoPage = propertyPage.map(propertyMapper::toDto);
        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/properties/search")
    public List<RealPropertyDto> searchProperties(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestHeader("Authorization") String token) {

        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));

        return propertyService.searchProperties(type, location, minPrice, maxPrice, email);
    }
}

