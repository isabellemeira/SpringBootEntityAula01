package com.controle_escolar.entity;

	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType; 
	import jakarta.persistence.Id; 
	import jakarta.persistence.Table; 

	@Entity
	@Table (name = "turma ")
	public class Turma {
		@Id 
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		
		private long IdAluno; 
		private String periodo;
		private String email;
		private int Ano;
		
		public long getIdAluno() {
			return IdAluno;
		}
		public void setIdAluno(long idAluno) {
			IdAluno = idAluno;
		}
		public String getPeriodo() {
			return periodo;
		}
		public void setPeriodo(String periodo) {
			this.periodo = periodo;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public int getAno() {
			return Ano;
		}
		public void setAno(int ano) {
			Ano = ano;
		}
		
		

	}