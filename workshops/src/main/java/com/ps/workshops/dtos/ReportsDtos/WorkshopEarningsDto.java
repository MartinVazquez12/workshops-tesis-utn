package com.ps.workshops.dtos.ReportsDtos;

import lombok.Data;

@Data
public class WorkshopEarningsDto {
    private String name;
    private String workshopType;
    private Boolean status;
    private Double earningsAprox;
    private Long enrolledCount;
}
