/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spring.universitas.controllers;

import com.spring.universitas.models.Mahasiswa;
import com.spring.universitas.models.MahasiswaDto;
import com.spring.universitas.services.MahasiswaRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Administrator
 */
@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    @Autowired
    private MahasiswaRepository repo;

    @GetMapping({"", "/"})
    public String showMahasiswaList(Model model) {
        List<Mahasiswa> mahasiswas = repo.findAll();
        model.addAttribute("mahasiswas", mahasiswas);
        return "mahasiswa/index";
    }

    @GetMapping("/create")
    public String showCreatePage(Model model) {
        MahasiswaDto mahasiswaDto = new MahasiswaDto();
        model.addAttribute("mahasiswaDto", mahasiswaDto);
        return "mahasiswa/create";
    }

    @PostMapping("/create")
    public String createMahasiswa(
            @Valid @ModelAttribute MahasiswaDto mahasiswaDto, BindingResult result
    ) {

        if (result.hasErrors()) {
            return "mahasiswa/create";
        }

        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.setNama(mahasiswaDto.getNama());
        mahasiswa.setNim(mahasiswaDto.getNim());
        mahasiswa.setSemester(mahasiswaDto.getSemester());
        mahasiswa.setIpk(mahasiswaDto.getIpk());

        repo.save(mahasiswa);
        return "redirect:/mahasiswa";
    }

    @GetMapping("/edit")
    public String showEditPage(Model model, @RequestParam int id) {

        try {
            Mahasiswa mahasiswa = repo.findById(id).get();
            model.addAttribute("mahasiswa", mahasiswa);

            MahasiswaDto mahasiswaDto = new MahasiswaDto();
            mahasiswaDto.setNama(mahasiswa.getNama());
            mahasiswaDto.setNim(mahasiswa.getNim());
            mahasiswaDto.setSemester(mahasiswa.getSemester());
            mahasiswaDto.setIpk(mahasiswa.getIpk());

            model.addAttribute("mahasiswaDto", mahasiswaDto);

        } catch (Exception e) {
            return "redirect:/mahasiswa";
        }
        return "mahasiswa/edit";
    }

    @PostMapping("/edit")
    public String editMahasiswa(Model model,
            @RequestParam int id,
            @Valid @ModelAttribute MahasiswaDto mahasiswaDto,
            BindingResult result
    ) {

        try {
            Mahasiswa mahasiswa = repo.findById(id).get();
            model.addAttribute("mahasiswa", mahasiswa);
            if (result.hasErrors()) {
                return "mahasiswa/edit";
            }

            mahasiswa.setNama(mahasiswaDto.getNama());
            mahasiswa.setNim(mahasiswaDto.getNim());
            mahasiswa.setSemester(mahasiswaDto.getSemester());
            mahasiswa.setIpk(mahasiswaDto.getIpk());
            
            
           repo.save(mahasiswa);

        } catch (Exception e) {
            return "redirect:/mahasiswa";
        }

        return "redirect:/mahasiswa";
    }
    
    @GetMapping("/delete")
    public String deleteMahasiswa(@RequestParam int id){
        
        try {
            Mahasiswa mahasiswa = repo.findById(id).get();
            //delete mahasiswa
            repo.delete(mahasiswa);
        } catch (Exception e) {
            return "redirect:/mahasiswa";
        }
        return "redirect:/mahasiswa";
    }

}
