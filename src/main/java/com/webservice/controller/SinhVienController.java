package com.webservice.controller;

import com.webservice.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getDanhSachSinhVien() {

        List<SinhVien> danhSach = new ArrayList<>();
        danhSach.add(new SinhVien("SV001", "Dương Gia Huy", 8.5));
        danhSach.add(new SinhVien("SV002", "Trần Thị B", 7.0));
        danhSach.add(new SinhVien("SV003", "Lê Văn C", 9.2));

        return danhSach;
    }
}