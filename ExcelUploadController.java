
//mfreturns
/*package in.saasvantage.mf_screener.controller;

import in.saasvantage.mf_screener.entity.MfReturns;

import in.saasvantage.mf_screener.service.ExcelProcessingService;
import in.saasvantage.mf_screener.service.MfReturnsImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/excel")
public class ExcelUploadController {

    @Autowired
    private MfReturnsImportService importService;

    @PostMapping("/upload")
    public ResponseEntity<List<MfReturns>> uploadExcel(@RequestParam("file") MultipartFile file) {
        //System.out.println("file="+file.getName());
        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".xlsx")) {

            return ResponseEntity.badRequest().build();
        }
        System.out.println("file="+file.getOriginalFilename());
        List<MfReturns> imported = importService.importFromExcel(file);
        return ResponseEntity.ok(imported);
    }
}*/
 



//scheme
/*package in.saasvantage.mf_screener.controller;

import in.saasvantage.mf_screener.service.ExcelProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/excel")
@CrossOrigin("*")
public class ExcelUploadController {

    @Autowired
    private ExcelProcessingService excelProcessingService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a valid Excel file.");
        }

        try {
            excelProcessingService.processExcelFile(file);
            return ResponseEntity.ok("Excel file processed successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error processing file: " + e.getMessage());
        }
    }
}*/


//mfreturnsterm

package in.saasvantage.mf_screener.controller;

import in.saasvantage.mf_screener.service.MfReturnsTermImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/returns-term")
@CrossOrigin("*")
public class ExcelUploadController {

    @Autowired
    private MfReturnsTermImportService mfReturnsTermImportService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadReturnsTermExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a valid Excel file.");
        }

        try {
            mfReturnsTermImportService.importExcel(file);
            return ResponseEntity.ok("Trailing returns imported successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(500).body("Import failed: " + e.getMessage());
        }
    }
}











