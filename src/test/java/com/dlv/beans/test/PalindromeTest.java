package com.dlv.beans.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.dlv.beans.PalindromeCheck;

public class PalindromeTest {
	
	@ParameterizedTest     // it means execute same method multiple times based on given inputs
	@ValueSource(strings= {"malayalam","racecar","madam","raghu"})
	public void testIsPalindrome(String str) {
		
		PalindromeCheck pc=new PalindromeCheck();
		
		boolean actual = pc.isPalindrome(str);
		
		assertTrue(actual);
		
	}

}
