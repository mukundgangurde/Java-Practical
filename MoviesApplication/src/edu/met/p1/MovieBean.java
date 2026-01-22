package edu.met.p1;

public class MovieBean {
	int mid;
	String mtitle;
	String Director;
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getMtitle() {
		return mtitle;
	}
	public void setMtitle(String mtitle) {
		this.mtitle = mtitle;
	}
	public String getDirector() {
		return Director;
	}
	public void setDirector(String director) {
		Director = director;
	}
	
	@Override
	public String toString() {
		return "MovieBean [mid=" + mid + ", mtitle=" + mtitle + ", Director=" + Director + "]";
	}
}
