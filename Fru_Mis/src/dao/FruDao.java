package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.naming.spi.DirStateFactory.Result;
import model.Fru;
import util.StringUtil;

public class FruDao {
	public int add(Connection con,Fru fruit)throws Exception{
		String sql="insert into fruit values(?,?,?,?,?)";//∞‡º∂ÃÌº”sql”Ôæ‰
		PreparedStatement pstmt=con.prepareStatement(sql);
		pstmt.setString(1, fruit.getNo());
		pstmt.setString(2, fruit.getName());
		pstmt.setString(3, fruit.getPric());
		pstmt.setString(4, fruit.getLoca());
		pstmt.setString(5, fruit.getSpec());
		return pstmt.executeUpdate();
	}	
	public static ResultSet list(Connection con,Fru fruit)throws Exception{
		StringBuffer sb=new StringBuffer("select * from fruit");
		if(StringUtil.isNotEmpty(fruit.getNo())){
			sb.append(" and ±‡∫≈ like '%"+fruit.getNo()+"%'");
		}
		PreparedStatement pstmt=con.prepareStatement(sb.toString().replaceFirst("and", "where"));
		return pstmt.executeQuery();
		}


}
