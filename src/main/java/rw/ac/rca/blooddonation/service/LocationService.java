package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.location.*;
import rw.ac.rca.blooddonation.repository.location.*;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LocationService {
    
    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;
    private final SectorRepository sectorRepository;
    private final CellRepository cellRepository;
    private final VillageRepository villageRepository;
    
    // ========== PROVINCE OPERATIONS ==========
    // Demonstrates ONE-TO-MANY: Province → Districts
    
    public Province createProvince(Province province) {
        if (provinceRepository.existsByCode(province.getCode())) {
            throw new IllegalStateException("Province with code " + province.getCode() + " already exists");
        }
        return provinceRepository.save(province);
    }
    
    public Province getProvinceById(Long id) {
        return provinceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Province not found with id: " + id));
    }
    
    public Province getProvinceWithDistricts(Long id) {
        return provinceRepository.findByIdWithDistricts(id)
            .orElseThrow(() -> new ResourceNotFoundException("Province not found with id: " + id));
    }
    
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }
    
    public Page<Province> getAllProvinces(Pageable pageable) {
        return provinceRepository.findAll(pageable);
    }
    
    public Province getProvinceByCode(String code) {
        return provinceRepository.findByCode(code)
            .orElseThrow(() -> new ResourceNotFoundException("Province", "code", code));
    }
    
    public Province getProvinceWithCompleteHierarchy(Long id) {
        return provinceRepository.findByIdWithDistricts(id)
            .orElseThrow(() -> new ResourceNotFoundException("Province", "id", id));
    }

    // ========== DISTRICT OPERATIONS ==========
    // Demonstrates MANY-TO-ONE: District → Province and ONE-TO-MANY: District → Sectors
    
    public District createDistrict(Long provinceId, District district) {
        Province province = getProvinceById(provinceId);
        
        if (districtRepository.existsByCode(district.getCode())) {
            throw new IllegalStateException("District with code " + district.getCode() + " already exists");
        }
        
        // Use helper method to maintain bidirectional relationship
        province.addDistrict(district);
        
        return districtRepository.save(district);
    }
    
    public District getDistrictById(Long id) {
        return districtRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("District not found with id: " + id));
    }
    
    public District getDistrictWithSectors(Long id) {
        return districtRepository.findByIdWithSectors(id)
            .orElseThrow(() -> new ResourceNotFoundException("District not found with id: " + id));
    }
    
    public List<District> getDistrictsByProvinceId(Long provinceId) {
        return districtRepository.findByProvinceId(provinceId);
    }
    
    public Page<District> getDistrictsByProvinceId(Long provinceId, Pageable pageable) {
        return districtRepository.findByProvinceId(provinceId, pageable);
    }
    
    public List<District> getAllDistricts() {
        return districtRepository.findAll();
    }
    
    // Method required by LocationController
    public List<District> getDistrictsByProvince(Long provinceId) {
        return getDistrictsByProvinceId(provinceId);
    }

    // ========== SECTOR OPERATIONS ==========
    // Demonstrates MANY-TO-ONE: Sector → District and ONE-TO-MANY: Sector → Cells
    
    public Sector createSector(Long districtId, Sector sector) {
        District district = getDistrictById(districtId);
        
        if (sectorRepository.existsByCode(sector.getCode())) {
            throw new IllegalStateException("Sector with code " + sector.getCode() + " already exists");
        }
        
        // Use helper method to maintain bidirectional relationship
        district.addSector(sector);
        
        return sectorRepository.save(sector);
    }
    
    public Sector getSectorById(Long id) {
        return sectorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sector not found with id: " + id));
    }
    
    public Sector getSectorWithCells(Long id) {
        return sectorRepository.findByIdWithCells(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sector not found with id: " + id));
    }
    
    public List<Sector> getSectorsByDistrictId(Long districtId) {
        return sectorRepository.findByDistrictId(districtId);
    }
    
    public Page<Sector> getSectorsByDistrictId(Long districtId, Pageable pageable) {
        return sectorRepository.findByDistrictId(districtId, pageable);
    }
    
    public List<Sector> getAllSectors() {
        return sectorRepository.findAll();
    }
    
    // Method required by LocationController
    public List<Sector> getSectorsByDistrict(Long districtId) {
        return getSectorsByDistrictId(districtId);
    }

    // ========== CELL OPERATIONS ==========
    // Demonstrates MANY-TO-ONE: Cell → Sector and ONE-TO-MANY: Cell → Villages
    
    public Cell createCell(Long sectorId, Cell cell) {
        Sector sector = getSectorById(sectorId);
        
        if (cellRepository.existsByCode(cell.getCode())) {
            throw new IllegalStateException("Cell with code " + cell.getCode() + " already exists");
        }
        
        // Use helper method to maintain bidirectional relationship
        sector.addCell(cell);
        
        return cellRepository.save(cell);
    }
    
    public Cell getCellById(Long id) {
        return cellRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cell not found with id: " + id));
    }
    
    public Cell getCellWithVillages(Long id) {
        return cellRepository.findByIdWithVillages(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cell not found with id: " + id));
    }
    
    public List<Cell> getCellsBySectorId(Long sectorId) {
        return cellRepository.findBySectorId(sectorId);
    }
    
    public Page<Cell> getCellsBySectorId(Long sectorId, Pageable pageable) {
        return cellRepository.findBySectorId(sectorId, pageable);
    }
    
    public List<Cell> getAllCells() {
        return cellRepository.findAll();
    }
    
    // Method required by LocationController
    public List<Cell> getCellsBySector(Long sectorId) {
        return getCellsBySectorId(sectorId);
    }

    // ========== VILLAGE OPERATIONS ==========
    // Demonstrates MANY-TO-ONE: Village → Cell and ONE-TO-MANY: Village → Users
    
    public Village createVillage(Long cellId, Village village) {
        Cell cell = getCellById(cellId);
        
        if (villageRepository.existsByCode(village.getCode())) {
            throw new IllegalStateException("Village with code " + village.getCode() + " already exists");
        }
        
        // Use helper method to maintain bidirectional relationship
        cell.addVillage(village);
        
        return villageRepository.save(village);
    }
    
    public Village getVillageById(Long id) {
        return villageRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Village not found with id: " + id));
    }
    
    public Village getVillageWithUsers(Long id) {
        return villageRepository.findByIdWithUsers(id)
            .orElseThrow(() -> new ResourceNotFoundException("Village not found with id: " + id));
    }
    
    public List<Village> getVillagesByCellId(Long cellId) {
        return villageRepository.findByCellId(cellId);
    }
    
    public Page<Village> getVillagesByCellId(Long cellId, Pageable pageable) {
        return villageRepository.findByCellId(cellId, pageable);
    }
    
    public List<Village> getAllVillages() {
        return villageRepository.findAll();
    }
    
    public List<Village> getVillagesByCell(Long cellId) {
        return getVillagesByCellId(cellId);
    }
}