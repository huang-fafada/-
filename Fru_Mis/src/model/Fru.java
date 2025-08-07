package model;

public class Fru {
	private String no;
	private String name;
	private String pric;
	private String loca;
	private String spec;
	public String getNo() {
		return no;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPric() {
		return pric;
	}
	public void setPric(String pric) {
		this.pric = pric;
	}
	public String getLoca() {
		return loca;
	}
	public void setLoca(String loca) {
		this. loca = loca;
	}
	public String getSpec() {
		return spec;
	}
	public void setSpec(String Spec) {
		this.spec = spec;
	}
	public Fru() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public  Fru(String no, String name, String pric, String loca, String spec)
	{
		super();
		this.no = no;
		this.name = name;
		this.pric = pric;
		this.loca = loca;
		this.spec = spec;
	}


}
