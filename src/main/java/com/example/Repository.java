/*
 * File: Repository.java
 * Author: Magyar Márk
 * Copyright: 2026, Magyar Márk
 * Group: Szoft II/N
 * Date: 2026-12-25
 * Github: https://github.com/DexTher22/herba_dolgozat03
 * Licenc: MIT
 */
package com.example;

import java.util.List;

public interface Repository {
    List<Herb> getHerbs() throws Exception;
}
