package in.er.gatekeeper.management.controller;

import in.er.gatekeeper.management.dto.RequestDto.RouteRequest;
import in.er.gatekeeper.management.dto.RequestDto.RouteStatusRequest;
import in.er.gatekeeper.management.dto.ResponseDto.RouteResponse;
import in.er.gatekeeper.management.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenant")
public class TenantRouteController {

    private final RouteService routeService;

    public TenantRouteController(RouteService routeService){
        this.routeService=routeService;
    }

    @PostMapping("/routes")
    public ResponseEntity<RouteResponse> create(@Valid @RequestBody RouteRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(routeService.create(request));
    }

    @GetMapping("/routes")
    public ResponseEntity<List<RouteResponse>> findAll(){
        return ResponseEntity.ok(routeService.findAllForTenant());
    }

    @GetMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(routeService.findById());
    }

    @PutMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody RouteRequest request){
        return ResponseEntity.ok(routeService.update(id,request));
    }

    @PatchMapping("/routes/{id}/status")
    public ResponseEntity<RouteResponse> changeStatus(@PathVariable Long id,
                                                @Valid @RequestBody RouteStatusRequest request){
        return ResponseEntity.ok(routeService.changeStatus(id,request));
    }

    @DeleteMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> delete(@PathVariable Long id){
        routeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
