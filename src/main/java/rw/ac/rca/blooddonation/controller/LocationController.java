package rw.ac.rca.blooddonation.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.rca.blooddonation.dto.ApiResponse;
import rw.ac.rca.blooddonation.model.location.*;
import rw.ac.rca.blooddonation.service.LocationService;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    // PROVINCE endpoints (demonstrates ONE-TO-MANY with Districts)
    @GetMapping("/provinces")
    public ResponseEntity<ApiResponse<List<Province>>> getAllProvinces() {
        List<Province> provinces = locationService.getAllProvinces();
        return ResponseEntity.ok(ApiResponse.success("Provinces retrieved successfully", provinces));
    }

    @GetMapping("/provinces/{id}")
    public ResponseEntity<ApiResponse<Province>> getProvinceById(@PathVariable Long id) {
        Province province = locationService.getProvinceById(id);
        return ResponseEntity.ok(ApiResponse.success("Province found", province));
    }

    @GetMapping("/provinces/code/{code}")
    public ResponseEntity<ApiResponse<Province>> getProvinceByCode(@PathVariable String code) {
        Province province = locationService.getProvinceByCode(code);
        return ResponseEntity.ok(ApiResponse.success("Province found", province));
    }

    // DISTRICT endpoints (demonstrates MANY-TO-ONE with Province and ONE-TO-MANY with Sectors)
    @GetMapping("/districts")
    public ResponseEntity<ApiResponse<List<District>>> getAllDistricts() {
        List<District> districts = locationService.getAllDistricts();
        return ResponseEntity.ok(ApiResponse.success("Districts retrieved successfully", districts));
    }

    @GetMapping("/districts/{id}")
    public ResponseEntity<ApiResponse<District>> getDistrictById(@PathVariable Long id) {
        District district = locationService.getDistrictById(id);
        return ResponseEntity.ok(ApiResponse.success("District found", district));
    }

    @GetMapping("/districts/province/{provinceId}")
    public ResponseEntity<ApiResponse<List<District>>> getDistrictsByProvince(@PathVariable Long provinceId) {
        List<District> districts = locationService.getDistrictsByProvince(provinceId);
        return ResponseEntity.ok(ApiResponse.success("Districts in province retrieved", districts));
    }

    // SECTOR endpoints (demonstrates MANY-TO-ONE with District and ONE-TO-MANY with Cells)
    @GetMapping("/sectors")
    public ResponseEntity<ApiResponse<List<Sector>>> getAllSectors() {
        List<Sector> sectors = locationService.getAllSectors();
        return ResponseEntity.ok(ApiResponse.success("Sectors retrieved successfully", sectors));
    }

    @GetMapping("/sectors/{id}")
    public ResponseEntity<ApiResponse<Sector>> getSectorById(@PathVariable Long id) {
        Sector sector = locationService.getSectorById(id);
        return ResponseEntity.ok(ApiResponse.success("Sector found", sector));
    }

    @GetMapping("/sectors/district/{districtId}")
    public ResponseEntity<ApiResponse<List<Sector>>> getSectorsByDistrict(@PathVariable Long districtId) {
        List<Sector> sectors = locationService.getSectorsByDistrict(districtId);
        return ResponseEntity.ok(ApiResponse.success("Sectors in district retrieved", sectors));
    }

    // CELL endpoints (demonstrates MANY-TO-ONE with Sector and ONE-TO-MANY with Villages)
    @GetMapping("/cells")
    public ResponseEntity<ApiResponse<List<Cell>>> getAllCells() {
        List<Cell> cells = locationService.getAllCells();
        return ResponseEntity.ok(ApiResponse.success("Cells retrieved successfully", cells));
    }

    @GetMapping("/cells/{id}")
    public ResponseEntity<ApiResponse<Cell>> getCellById(@PathVariable Long id) {
        Cell cell = locationService.getCellById(id);
        return ResponseEntity.ok(ApiResponse.success("Cell found", cell));
    }

    @GetMapping("/cells/sector/{sectorId}")
    public ResponseEntity<ApiResponse<List<Cell>>> getCellsBySector(@PathVariable Long sectorId) {
        List<Cell> cells = locationService.getCellsBySector(sectorId);
        return ResponseEntity.ok(ApiResponse.success("Cells in sector retrieved", cells));
    }

    // VILLAGE endpoints (demonstrates MANY-TO-ONE with Cell)
    @GetMapping("/villages")
    public ResponseEntity<ApiResponse<List<Village>>> getAllVillages() {
        List<Village> villages = locationService.getAllVillages();
        return ResponseEntity.ok(ApiResponse.success("Villages retrieved successfully", villages));
    }

    @GetMapping("/villages/{id}")
    public ResponseEntity<ApiResponse<Village>> getVillageById(@PathVariable Long id) {
        Village village = locationService.getVillageById(id);
        return ResponseEntity.ok(ApiResponse.success("Village found", village));
    }

    @GetMapping("/villages/cell/{cellId}")
    public ResponseEntity<ApiResponse<List<Village>>> getVillagesByCell(@PathVariable Long cellId) {
        List<Village> villages = locationService.getVillagesByCell(cellId);
        return ResponseEntity.ok(ApiResponse.success("Villages in cell retrieved", villages));
    }

    // Complete hierarchy query
    @GetMapping("/hierarchy/province/{provinceId}")
    public ResponseEntity<ApiResponse<Province>> getCompleteHierarchy(@PathVariable Long provinceId) {
        Province province = locationService.getProvinceWithCompleteHierarchy(provinceId);
        return ResponseEntity.ok(ApiResponse.success("Complete location hierarchy retrieved", province));
    }
}
