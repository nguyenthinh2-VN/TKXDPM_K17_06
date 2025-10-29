package com.cgm.mapper;

import com.cgm.InputDTO;
import nhan2so.InputData;

public class InputDataMapper {
    
    /**
     * Chuyển đổi InputDTO (String) từ Web layer sang InputData (int) cho Use Case layer
     * Giống như desktop.Nhan2SoController.execute() làm
     */
    public static InputData toInputData(InputDTO dto) {
        InputData inputData = new InputData();
        inputData.num1 = Integer.parseInt(dto.num1);
        inputData.num2 = Integer.parseInt(dto.num2);
        return inputData;
    }
}
