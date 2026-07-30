package com.ferreteriajpa.ferreteriajpa.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ferreteriajpa.ferreteriajpa.Entity.Usuarios;

public interface Repo_Usuarios extends JpaRepository<Usuarios,Long>{
    Optional<Usuarios> findByUsuario(String usuario);
}
