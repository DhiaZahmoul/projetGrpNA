public interface Element {
 boolean isSolide();
 boolean isPoussable();
 boolean isOpen();
 String getNom();
 Piece getPieceEntree(Direction dirEntree);
}
