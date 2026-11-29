package com.entities.OnetoMany;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OrderColumn;
import javax.persistence.Table;
@Entity
@Table(name="qestion_table")
public class Questions {
	
	@Id
	@GeneratedValue
	private int qid;
	private String qestion;
	
	@OneToMany(targetEntity=Answer.class, cascade=CascadeType.ALL)
	//optional i is created automaticall
	@JoinColumn(name="qid")
	@OrderColumn(name="ans_index")
	private List<Answer> ans;
	
	
	//if its for many entity 
//	@OneToMany(cascade = CascadeType.ALL)
//    @JoinColumn(name = "qid")
//    @OrderColumn(name = "comment_index")
//    private Comment comments;
	//add another entity with anothation onetomany to link to many entity

	public int getQid() {
		return qid;
	}

	public void setQid(int qid) {
		this.qid = qid;
	}

	public String getQestion() {
		return qestion;
	}

	public void setQestion(String qestion) {
		this.qestion = qestion;
	}

	public List<Answer> getAns() {
		return ans;
	}

	public void setAns(List<Answer> ans) {
		this.ans = ans;
	}
	
	
	
}
