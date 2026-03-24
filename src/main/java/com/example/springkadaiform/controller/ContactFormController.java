package com.example.springkadaiform.controller;

import org.springframework.core.Conventions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

@Controller
public class ContactFormController {
	
	@GetMapping("/form")
	public String contactForm(Model model) {
		
		// ビューへフォームクラスのインスタンスを渡す
		if(!model.containsAttribute("contactForm")) {
		model.addAttribute("contactForm", new ContactForm());
		}
		
		// フォーム画面のHTMLを返す
		return "contactFormView";
	}
	
	@PostMapping("/confirm")
	public String confirm(Model model, RedirectAttributes redirectAttributes,
			@Validated ContactForm form, BindingResult result) {
		
		// バリデーションエラーがあれば、/formにバリデーション結果を返す
		if(result.hasErrors()) {
			
			redirectAttributes.addFlashAttribute("contactForm", form);
			
			redirectAttributes.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX
					+ Conventions.getVariableName(form), result);
			
			return "redirect:/form";
		}
		
		// 受け取ったフォームの内容を確認画面のビューへ渡す
		model.addAttribute("form", form);
		
		// 確認画面のHTMLを返す
		return "confirmView";
	}
}