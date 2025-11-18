package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.service.IDoctorMgmtService;
import com.nt.vo.DoctorVO;

import jakarta.servlet.http.HttpSession;
@Controller
public class DoctorOperationsController {

	@Autowired
	private IDoctorMgmtService service;
	
	@GetMapping("/")
	private String ShowHome() 
	{
//		return lvn
		return "welcome";
	}
	@GetMapping("/report")
	public String ShowReport(Map<String,Object> map) 
	{
		System.out.println("DoctorOperationsController.showReport()");
//		use service 
		List<DoctorVO> listVO = service.findAllDoctors();
		
//		keep the results in shared Memory
		map.put("doctorsList", listVO);
		
//		return lvn
		return "show_report";
	}
	
    @GetMapping("/register") //for register Doctor form page launching
    public String showregisterDoctorForm(@ModelAttribute("DocVO") DoctorVO vo) 
    {
//    	return lvn register Doctor form page
    	return "register_doctor_form";
    }
   /* 
   @PostMapping("/register") // this method has one major problem if we refresh the page after  inserting values then it will insert the duplicate record inside the table as may times you refresh the page
   public String registerDoctor(@ModelAttribute("DocVO") DoctorVO vo,Map<String,Object>map ) 
   {
	   System.out.println("DoctorOperationsController.registerDoctor()");
//	   use service
	   String msg = service.registerDoctor(vo);
	   List<DoctorVO> listVO = service.findAllDoctors();
//	   keep the results in model Attribute 
	   map.put("resultMsg", msg);
	   map.put("doctorsList",listVO);
//	   return lvn
	   return "show_report";
   }
   
   @PostMapping("/register")//solution 1
   public String registerDoctor(@ModelAttribute("DocVO") DoctorVO vo,Map<String,Object> map) 
   {
	   System.out.println("DoctorOperationsController.registerDoctor()");
//	   use service
	   String msg = service.registerDoctor(vo);
//	   keep  the result in Model Attribute
	   map.put("resultMsg", msg);
//	   return Lvn
	   return "redirect:report";
   }
   
   @PostMapping("/register")//solution
   public String registerDoctor(@ModelAttribute("DocVO") DoctorVO vo,RedirectAttributes attrs) 
   {
	   System.out.println("DoctorOperationsController.registerDoctor()");
//	   use service
	   String msg = service.registerDoctor(vo);
//	   keep  the result in Model Attribute
	   attrs.addFlashAttribute("resultMsg", msg);// these flash attributes are having redirection scope
//	   return Lvn
	   return "redirect:report";
   }
    
    @PostMapping("/register") // solution 2 Best Approach
    public String registerDoctor(@ModelAttribute("DocVO") DoctorVO vo, RedirectAttributes attrs ) 
    {
    	System.out.println("DoctorOperationsController.registerDoctor()");
//    	use service
    	String msg = service.registerDoctor(vo);
    	
//    	keep the results as flash Model Attribute
    	attrs.addFlashAttribute("resultMsg", msg);
    	
//    	return lvn
    	return "redirect:report";
    }

    */
    @PostMapping("/register")//solution 3
    public String registerDoctor(@ModelAttribute("DocVO") DoctorVO vo,HttpSession ses) 
    {
 	   System.out.println("DoctorOperationsController.registerDoctor()");
// 	   use service
 	   String msg = service.registerDoctor(vo);
// 	   keep  the result in Model Attribute
 	   ses.setAttribute("resultMsg", msg);
// 	   return Lvn
 	   return "redirect:report";
    }
    @GetMapping("/edit")
    public String showEditDoctorFormPage(@RequestParam("no") int no,@ModelAttribute("DocVO") DoctorVO vo) 
    {
//    	use service 
    	DoctorVO vo1  =  service.showDoctorByID(no);
//    	copy  vo1 obj data to vo
    	BeanUtils.copyProperties(vo1, vo);
//    	return lvn for edit page
    	return "edit_doctor_form";
    }
    @PostMapping("/edit")
    public String editDoctor(@ModelAttribute("DocVO") DoctorVO vo,RedirectAttributes attrs) 
    {
    	System.out.println("DoctorOperationsController.editDoctor()");
//    	use service
    	String msg = service.editDoctor(vo);
//    	keep the results as flash model attribute
    	attrs.addFlashAttribute("resultMsg", msg);
//    	redirect the request 
    	return "redirect:report";
    }
    
    @GetMapping("/delete")
    public String removeDoctor(@RequestParam("no") int no,RedirectAttributes attrs) throws Exception
    {
    	System.out.println("DoctorOperationsController.removeDoctor()");
    	
//    	use service
    	String msg = service.removeDoctor(no);
//    	keep the result as model attribute
    	attrs.addFlashAttribute("resultMsg", msg);
    	
//    	forward the request 
    	return "redirect:report";
    }
	
}
