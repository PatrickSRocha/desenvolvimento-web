package com.patrick.desenvolvimento_web.validation;

import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.enums.StatusEnum;
import com.patrick.desenvolvimento_web.exception.BadRequestException;
import com.patrick.desenvolvimento_web.exception.ConflictException;

@Component
public class ApplicationValidations {
    
    public void checkExistsName(boolean condition) {
        if (condition) {
            throw new ConflictException("Nome já cadastrado no sistema.");
        }
    }

    public void checkPage(int page) {
        if(page < 0) {
            throw new BadRequestException("A página não pode ser negativa.");
        }
    }

    public void checkSize(int size) {
        if(size != 10 && size != 20) {
            throw new BadRequestException("A quantidade de elementos por página só pode ser 10 ou 20.");
        }
    }

    public void checkStatusProcess(StatusEnum statusOrder) {
        if (statusOrder == StatusEnum.PROCESS) {
            throw new BadRequestException("Pedido já processado.");
        }
    }
}
