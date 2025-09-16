package com.jerrycode.gym_services.business.controller;

import com.jerrycode.gym_services.business.service.CompanyProfileManager;
import com.jerrycode.gym_services.request.CompanyProfileRequest;
import com.jerrycode.gym_services.response.CompanyProfileResponse;
import com.jerrycode.gym_services.response.Response;
import com.jerrycode.gym_services.utils.RoleCheck;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;

import static com.jerrycode.gym_services.response.BuildResponseEntity.buildResponseEntity;

@RestController
@RequestMapping("/api/company")
public class CompanyProfileController {

    private static final Logger logger = LoggerFactory.getLogger(CompanyProfileController.class);
    private final CompanyProfileManager companyProfileManager;

    public CompanyProfileController(CompanyProfileManager companyProfileManager) {
        this.companyProfileManager = companyProfileManager;
    }

    /**
     * Multipurpose endpoint for creating/updating company profile
     * Handles both scenarios: with logo and without logo
     * Content-Type: multipart/form-data (supports both logo file and JSON-like form data)
     */
    @RoleCheck({"admin", "user"})
    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<Response<CompanyProfileResponse>> createOrUpdateCompanyProfile(
            @ModelAttribute @Valid CompanyProfileRequest request,
            @RequestParam(value = "logo", required = false) MultipartFile logo) {
        
        if (logo != null && !logo.isEmpty()) {
            logger.info("Processing company profile update WITH logo - File: {}, Size: {} bytes", 
                       logo.getOriginalFilename(), logo.getSize());
        } else {
            logger.info("Processing company profile update WITHOUT logo");
        }
        
        logger.debug("Company profile request details: {}", request);
        
        Response<CompanyProfileResponse> response = companyProfileManager
                .updateOrCreateCompanyProfile(request, logo);
        
        logger.info("Company profile operation completed - Success: {}, Message: {}", 
                   response.isSuccess(), response.getMessage());
        
        return buildResponseEntity(response);
    }

    /**
     * Alternative JSON endpoint for scenarios where multipart/form-data is not suitable
     * This endpoint only handles requests without logo uploads
     */
    @RoleCheck({"admin", "user"})
    @PutMapping(consumes = {"application/json"})
    public ResponseEntity<Response<CompanyProfileResponse>> updateCompanyProfileJson(
            @RequestBody @Valid CompanyProfileRequest request) {
        
        logger.info("Processing company profile update via JSON (no logo support)");
        logger.debug("Company profile request details: {}", request);
        
        Response<CompanyProfileResponse> response = companyProfileManager
                .updateOrCreateCompanyProfile(request, null);
        
        logger.info("Company profile JSON operation completed - Success: {}, Message: {}", 
                   response.isSuccess(), response.getMessage());
        
        return buildResponseEntity(response);
    }

    @RoleCheck({"admin", "user"})
    @GetMapping()
    public ResponseEntity<Response<CompanyProfileResponse>> getCompanyProfile() {
        logger.info("Fetching company profile");
        Response<CompanyProfileResponse> response = companyProfileManager.getCompanyProfile();
        logger.info("Fetched Company Profile Response - Success: {}", response.isSuccess());
        return buildResponseEntity(response);
    }

    @RoleCheck({"admin", "user"})
    @GetMapping("/user/{userId}")
    public ResponseEntity<Response<CompanyProfileResponse>> getUserCompanyProfile(@PathVariable Long userId) {
        logger.info("Fetching company profile for user ID: {}", userId);
        Response<CompanyProfileResponse> response = companyProfileManager.getCompanyProfileByUserId(userId);
        logger.info("Fetched Company Profile for User {} - Success: {}", userId, response.isSuccess());
        return buildResponseEntity(response);
    }

    @RoleCheck({"admin"})
    @DeleteMapping()
    public ResponseEntity<Response<CompanyProfileResponse>> deleteCompanyProfile() {
        logger.info("Deleting company profile");
        Response<CompanyProfileResponse> response = companyProfileManager.deleteCompanyProfile();
        logger.info("Delete Company Profile - Success: {}", response.isSuccess());
        return buildResponseEntity(response);
    }
}