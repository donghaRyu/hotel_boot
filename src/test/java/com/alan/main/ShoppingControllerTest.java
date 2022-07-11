package com.alan.main;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.alan.cms.account.dao.AccountDao;
import com.alan.cms.account.service.AccountServiceImpl;
import com.alan.cms.account.vo.AccountVo;
import com.alan.mall.shopping.controller.ShoppingController;

@WebMvcTest(ShoppingController.class)
@AutoConfigureMockMvc
@AutoConfigureTestDatabase(replace=AutoConfigureTestDatabase.Replace.NONE)
class ShoppingControllerTest {

	@Autowired
	MockMvc mockMvc;
	
//	@Mock
//	AccountServiceImpl mockAccountService;
//	
	@Mock
	AccountDao mockAccountDao;
	
	@Mock
	AccountVo mockAccountVo;
	
//	@Test
//	public void verifyTet() {
//		List<String> testMockList = mock(ArrayList.class);
//	    
//	    testMockList.add("1");
//	    testMockList.add("2");
//	    testMockList.add("3");
//	    testMockList.add("3");
//	    
//	    verify(testMockList, atLeastOnce()).add("1");
//	    verify(testMockList, atLeast(2)).add("3");
//	    verify(testMockList, atMost(4)).add(anyString());
//	    verify(testMockList, atMost(4)).add("123");
//	    verify(testMockList, times(1)).add("1");
//	    verify(testMockList, times(2)).add("3");
//	    verify(testMockList, times(4)).add(anyString());
//	    verify(testMockList, never()).add("4");
//	    verify(testMockList, times(0)).add("4");
//	    //assertNull("1", testMockList.get(0)); 
//	}
//	
//	@Test
//	public void whenThenTest() {
//	    Map<String, String> testMockMap = mock(Map.class);
//	    
//	    when(testMockMap.get("id")).thenReturn("id");
//	    when(testMockMap.get("pw")).thenReturn("pw");
//	    verify(testMockMap, atMost(2)).get(anyString());
//	    assertEquals("id", (testMockMap.get("id")));
//	    assertEquals("pw", (testMockMap.get("pw")));
//	}
//	
//	@Test
//	public void throwExceptionTest() {
//	    Map<String, String> testMockMap = mock(Map.class);
//	    
//	    Assertions.assertThrows(RuntimeException.class,()->{
//	    	when(testMockMap.get("name4")).thenThrow(new RuntimeException());
//	    	testMockMap.get("name4");
//	    });
//	    
//	    
//	    
//	}
//	
//	@Test
//	void testHome() throws Exception{
//		//when(mockAccountDao.selectAccountListCount(mockAccountVo)).then;
//		mockMvc.perform(get("/hello"))
//			.andExpect(jsonPath("$.result").value(25));
//		
//		//fail("Not yet implemented");
//	}
	@Test
	void testest() throws SQLException {
		when(mockAccountDao.selectAccountListCount(mockAccountVo)).thenReturn(25);
		assertThat(mockAccountDao.selectAccountListCount(mockAccountVo)).isEqualTo(25);		
	}

}
