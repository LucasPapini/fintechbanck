package br.com.lucaspapini.teste.recebido.controlles;

import br.com.lucaspapini.teste.recebido.dto.*;
import br.com.lucaspapini.teste.recebido.services.TransacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.net.URI;

@RestController
@RequestMapping(value = "/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoService service;

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(value = "/my/{id}")
    public ResponseEntity<Page<TransacoesResponseDTO>> myTransaction(@PathVariable Long id, Pageable pageable){
        Page<TransacoesResponseDTO> dto = service.getMyAllTransaction(id, pageable);
        return  ResponseEntity.ok(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping(value = "/deposito")
    public ResponseEntity<DepositResponseDTO> createNewDeposit(@RequestBody DepositCreateDTO deposit){
        DepositResponseDTO deposito = service.create(deposit);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(deposito.getId())
                .toUri();

        return ResponseEntity.created(uri).body(deposito);
    }

    @PostMapping(value = "/pagamento")
    public ResponseEntity<PagamentoResponseContaDTO> paymentInvoice(@RequestBody PagamentoCreateContaDTO payment){
        PagamentoResponseContaDTO dto = service.createPayment(payment);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(dto.getId())
                .toUri();

        return ResponseEntity.created(uri).body(dto);
    }
}
