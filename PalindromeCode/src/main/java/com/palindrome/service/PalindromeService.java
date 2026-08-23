package com.palindrome.service;

import org.springframework.stereotype.Service;

@Service
public class PalindromeService {

	public boolean checkPalindromeOrNot(String inputString) {
		int start = 0;
		int end = inputString.length() - 1;
		while (start < end) {
			char fchar = inputString.charAt(start);
			char echar = inputString.charAt(end);
			if (fchar != echar) {
				return false;
			}
			start++;
			end--;
		}
		return true;

	}

}
