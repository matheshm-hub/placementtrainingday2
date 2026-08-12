package Encapsulation;

public class ReportCard {
	private int sId;
    private String Name;
    private int m1, m2, m3, m4, m5;
    private int Total;
    private float avg;
    private String Grade;
    
	public ReportCard(int sId, String Name, int m1, int m2, int m3, int m4, int m5) {
		this.sId = sId;
		this.Name = Name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.m4 = m4;
		this.m5 = m5;
	}
	public int getsId() {
		return sId;
	}
	public void setsId(int sId) {
		this.sId = sId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getM1() {
		return m1;
	}
	public void setM1(int m1) {
		this.m1 = m1;
	}
	public int getM2() {
		return m2;
	}
	public void setM2(int m2) {
		this.m2 = m2;
	}
	public int getM3() {
		return m3;
	}
	public void setM3(int m3) {
		this.m3 = m3;
	}
	public int getM4() {
		return m4;
	}
	public void setM4(int m4) {
		this.m4 = m4;
	}
	public int getM5() {
		return m5;
	}
	public void setM5(int m5) {
		this.m5 = m5;
	}
	public int getTotal() {
		return Total;
	}
	
	public float getAvg() {
		return avg;
	}
	
	public String getGrade() {
		return Grade;
	}
	
	void calculate(int m1, int m2, int m3, int m4, int m5) {
        avg = (m1 + m2 + m3 + m4 + m5) / 5.0f;
    }

    void getDetails() {
        System.out.println(this.sId + "," + this.Name + "," + this.avg+","+this.Grade+","+this.Total);
    }

    void calculateResult() {
        Total = m1 + m2 + m3 + m4 + m5;
        avg = Total / 5.0f;

        if (avg >= 90) {
            Grade = "O";
        } 
        else if (avg > 75) {
            Grade = "A+";
        } 
        else if (avg > 40) {
            Grade = "A";
        } 
        else {
            Grade = "F";
        }
    }
	

}
