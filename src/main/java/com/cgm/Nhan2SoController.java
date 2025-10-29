package com.cgm;

import com.cgm.mapper.InputDataMapper;
import lombok.AllArgsConstructor;
import nhan2so.InputBoundary;
import nhan2so.InputData;
import nhan2so.OutputData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class Nhan2SoController {
    
    private final InputBoundary inputBoundary;


    @PostMapping("/multiply")
    public OutputData multiply(@RequestBody InputDTO inputDTO) {
        // 1. Chuyển đổi DTO (String) sang InputData (int) - giống desktop.Nhan2SoController
        InputData inputData = InputDataMapper.toInputData(inputDTO);
        
        // 2. Gọi Use Case qua InputBoundary
        return inputBoundary.execute(inputData);
        //     ↑
        //     Spring Boot nhận OutputData object
        //     Tự động convert thành JSON:
        //     { "result": 15 }
    }

}
