package com.travelease.reservation.feign;
import com.travelease.reservation.dto.ReservationDtos.ApiResponse; import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*; import java.util.*;
@FeignClient(name="property-service") public interface PropertyFeignClient { @GetMapping("/api/room-types") ApiResponse<List<Map<String,Object>>> roomTypes(@RequestParam Long propertyId); @GetMapping("/api/rooms") ApiResponse<List<Map<String,Object>>> rooms(@RequestParam Long roomTypeId,@RequestParam String status); }
