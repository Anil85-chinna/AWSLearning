package com.palindrome.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.palindrome.service.PalindromeService;
import com.palindrome.utilities.inputRequestJson;

@RestController
@RequestMapping("/Pali")
public class PalindromeController {
	@Autowired
	private PalindromeService paliService;

	@PostMapping("/checkPalindrome")
	public ResponseEntity<?> checkPalindromeOrNot(@RequestBody  inputRequestJson request) {
		String getWord=request.getWord();
		if (getWord == null || getWord.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Input string is missing ");
		}
		Boolean resultOfPalindromeLogic = paliService.checkPalindromeOrNot(getWord.toLowerCase());
		if (resultOfPalindromeLogic) {
			return ResponseEntity.ok("true");
		} else {
			return ResponseEntity.ok("false");
		}
	}

}
