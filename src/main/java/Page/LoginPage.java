package Page;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;
	
	public LoginPage(Page page) {
		this.page = page; 
	}
	
	private String txtName ="[name='username']";
	private String txtPwd ="[name='password']";
	private String btnLogin = "[type='submit']";
	private String dashboard = "[h6]";
	
	public void loginPage(String name,String pass){
		page.fill(txtName, name);
		page.fill(txtPwd, pass);
		page.click(btnLogin);
		page.getByAltText("Dashboard");
	}
}
