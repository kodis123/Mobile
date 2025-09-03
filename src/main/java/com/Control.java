package com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Control {
@GetMapping(value="/first")
public List<Car> F(@RequestBody List<Car>f) {
	return f;
}
@GetMapping(value="/single")
public List<String> brat(@RequestBody List<Car>b) {
	return b.stream().map(x->x.getBrand()).collect(Collectors.toList());
}
@GetMapping(value="/cup")
public Long la(@RequestBody List<Car> l) {
	return l.stream().map(z->z.getPrice()).count();
}
@GetMapping(value="/dis")
public List<String>dic(@RequestBody List<Car> d) {
	return d.stream().map(c->c.getModel()).distinct().collect(Collectors.toList());
}
@GetMapping(value="/sort")
public List<Integer> so(@RequestBody List<Car> a) {
	return a.stream().map(u->u.getPrice()).sorted().collect(Collectors.toList());
}
@GetMapping(value="/sl")
public List<Integer>skp(@RequestBody List<Car> c) {
	return c.stream().map(x->x.getPrice()).sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
}
@GetMapping(value="/max")
public Integer m(@RequestBody List<Car> M) {
	return M.stream().map(x->x.getBrand().length()).max(Comparable::compareTo).get();
}
@GetMapping(value="/Max1")
public Car ma(@RequestBody List<Car> s) {
	return s.stream().max(Comparator.comparing(Car::getPrice)).get();
}
@GetMapping(value="/min") 
public Integer mi(@RequestBody List<Car> i) {
	return i.stream().map(x->x.getPrice()).min(Comparable::compareTo).get();
}
@GetMapping(value="/Min1")
public Car mx(@RequestBody List<Car> j) {
	return j.stream().min(Comparator.comparing(Car::getPrice)).get();
}
@GetMapping(value="smax")
public List<Car>smax(@RequestBody List<Car> sm) {
	return sm.stream().sorted(Comparator.comparing(Car::getPrice).reversed()).skip(1).limit(1).collect(Collectors.toList());
}
@GetMapping(value="/val")
public List<Car> va(@RequestBody List<Car> vc) {
	return vc.stream().filter(x->x.getBrand().length()>5).collect(Collectors.toList());
}
@GetMapping(value="/fmap")
public List<Integer> mar(@RequestParam List<Integer> a,@RequestParam List<Integer> b ) {
	List<List<Integer>> merge = Arrays.asList(a,b);
	return merge.stream().flatMap(x->x.stream()).collect(Collectors.toList());
}
@GetMapping(value="Fmap/{a}/{b}")
public List<Integer> mer(@PathVariable List<Integer> a,@PathVariable List<Integer> b) {
	List<List<Integer>> merg=Arrays.asList(a,b);
	return merg.stream().flatMap(x->x.stream()).collect(Collectors.toList());
}
}
